package com.sky.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sky.constant.JwtClaimsConstant;
import com.sky.constant.LoginConstant;
import com.sky.constant.MessageConstant;
import com.sky.dto.UserLoginDTO;
import com.sky.entity.User;
import com.sky.exception.LoginFailedException;
import com.sky.mapper.UserMapper;
import com.sky.properties.JwtProperties;
import com.sky.properties.WeChatProperties;
import com.sky.service.UserService;
import com.sky.utils.HttpClientUtil;
import com.sky.utils.JwtUtil;
import com.sky.vo.UserLoginVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Yee
 */
@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private JwtProperties jwtProperties;

    @Autowired
    private WeChatProperties weChatProperties;

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserLoginVO wxLogin(UserLoginDTO userLoginDTO) {

        String openid = getOpenidStr(userLoginDTO);
        if (openid == null) {
            throw new LoginFailedException(MessageConstant.LOGIN_FAILED);
        }

        User user = userMapper.getUserByOpenId(openid);
        if (user == null){
            user = User.builder()
                    .openid(openid)
                    .build();
            userMapper.insertUser( user);
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.USER_ID, user.getId());
        String token = JwtUtil.createJWT(jwtProperties.getUserSecretKey(), jwtProperties.getUserTtl(), claims);
        return UserLoginVO.builder()
                .id(user.getId())
                .openid(user.getOpenid())
                .token(token)
                .build();
    }

    private String getOpenidStr(UserLoginDTO userLoginDTO) {
        Map<String, String> requestParam = new HashMap<>();
        requestParam.put(LoginConstant.APPID, weChatProperties.getAppid());
        requestParam.put(LoginConstant.SECRET, weChatProperties.getSecret());
        requestParam.put(LoginConstant.JS_CODE, userLoginDTO.getCode());
        requestParam.put(LoginConstant.GRANT_TYPE,LoginConstant.GRANT_TYPE_VALUE);
        String responseJson = HttpClientUtil.doGet(LoginConstant.WX_LOGIN_URL, requestParam);
        JSONObject jsonObject = JSON.parseObject(responseJson);
        return jsonObject.getString(LoginConstant.OPENID);
    }

}
