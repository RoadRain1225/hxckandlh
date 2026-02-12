package com.lihao.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.lihao.Mapper.EmpExprMapper;
import com.lihao.Mapper.EmpMapper;
import com.lihao.pojo.*;
import com.lihao.service.EmpService;
import com.lihao.utils.CurrentHolder;
import com.lihao.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 员工管理
 */
@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    @Override
    public PageResult<Emp> finAll(Integer page, Integer pageSize) {
        //获取查询总记入数
        PageResult<Emp> empList = new PageResult<>();
        empList.setTotal(empMapper.count());

        //把查询数据放到集合
        List<Emp> emps = empMapper.finAll((page - 1) * pageSize, pageSize);
        empList.setRows(emps);


        return empList;
    }

    @Override
    public PageResult<Emp> list(EmpQueryParam param) {
        // 1. 先开启分页（关键！必须在查询前调用）
        PageHelper.startPage(param.getPage(), param.getPageSize());  //只对紧跟着的那个查询的返回集合生效
        List<Emp> empList = empMapper.list(param);
        //使用PageHelper分页工具
        Page<Emp> p = (Page<Emp>) empList;

        //封装结果
        return new PageResult<>(p.getTotal(), p.getResult());
    }


    /**保存员工基本信息
     * @param emp  请求体1
     */
    @Transactional(rollbackFor = {Exception.class})   // 开启事务,保证数据的一致性
    @Override
    public void save(Emp emp) {
        //首先得更新创建日期与修改日期
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        //插入信息
        empMapper.insert(emp);

        //3. 保存员工的工作经历信息 - 批量
        //得到需要保存的员工ID
        Integer empId = emp.getId();
        List<EmpExpr> exprList = emp.getExprList();
        //判断工作经历集合是否为空
        if (!CollectionUtils.isEmpty(exprList)) {
            exprList.forEach(empExpr -> empExpr.setEmpId(empId));
            empMapper.exprInsert(exprList);
        }


    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<Integer> ids) {
        //删除emp表的信息
        empMapper.deleteById(ids);

        //删除expr表的信息

        empExprMapper.deleteByEmpId(ids);

    }

    @Override
    public Emp selectById(Integer id) {

        //根据ID查询到员工基本信息

         Emp emp = empMapper.selectById(id);




        return emp;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void uptade(Emp emp) {

        //1.在保存员工信息
        //.1 保存基本员工信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateEmp(emp);

        //1.先删除这个员工的工作经历数据
        Integer Id = emp.getId();
        empExprMapper.deleteByEmpId(Arrays.asList(Id));



        //2.2 保存员工经历信息

        Integer empId= emp.getId();  //主键返回得到的

        List<EmpExpr> exprList = emp.getExprList();
        if (!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> empExpr.setEmpId(empId));
            empMapper.exprInsert(exprList);
        }


    }

    /**
     * 查询所有员工
     * @return
     */
    @Override
    public List<Emp> selectFinall() {
        List<Emp>  empList   = empMapper.selectFinall();

        return empList;
    }

    /**
     * 根据用户名和密码查询员工信息
     * @param emp
     * @return
     */
    @Override
    public LoginInfo selectByUsernameAndPassword(Emp emp) {
            //根据用户名和密码查询员工信息
         LoginInfo loginInfo  =  empMapper.selectByUsernameAndPassword(emp);
        if (loginInfo != null) {
            //生成JWT令牌
            //准备数据
            Map<String, Object> dataMap = new HashMap<>() ;
            dataMap.put("id", loginInfo.getId());
            dataMap.put("username", loginInfo.getUsername());
            //生成令牌
            String token = JwtUtils.generateJwt(dataMap);
            loginInfo.setToken(token);
            return loginInfo;
        }
        return null;
    }


  /**
     * 查询操作日志
     * @param param
     * @return
     */
    @Override
    public List<OperateLog> logList(OperateLog  param) {
        //引入分页查询工具
        PageHelper.startPage(param.getPage() ,param.getPageSize());

        List<OperateLog> list = empMapper.logList();

        String currentUsername = CurrentHolder.getCurrentUsername();

        list.forEach(operateLog -> operateLog.setOperateEmpName(currentUsername));

        return list;
    }




}




