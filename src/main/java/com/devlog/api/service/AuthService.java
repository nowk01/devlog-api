package com.devlog.api.service;

import com.devlog.api.domain.dto.LoginUser;
import com.devlog.api.domain.dto.MemberDto;
import com.devlog.api.domain.dto.TokenRequestDto;
import com.devlog.api.security.JwtToken;

public interface AuthService {
	public JwtToken login(String username, String password) throws Exception;
	public JwtToken reissue(TokenRequestDto tokenRequestDto) throws Exception;
	public MemberDto findById(String login_id);
	public String findByAuthority(String login_id);
	
	public LoginUser getLoginUser(String accessToken);
}
