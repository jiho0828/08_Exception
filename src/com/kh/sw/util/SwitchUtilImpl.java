package com.kh.sw.util;

import com.kh.sw.exception.SwitchBoomException;
import com.kh.sw.model.vo.Switch;

public class SwitchUtilImpl implements SwitchUtil {

	@Override
	public boolean toggle(Switch s) {
		boom();
		s.setOn(!s.isOn());
		
		// 현재 on의 필드값 -> 돌려주기전에 반전을 해주어야함
		
		return s.isOn();
	}
	/**
	 * 이 메소드는 스위치를 눌렀을 때 폭발 확률을 계산하는 메소드
	 * 10% 확률로 SwitchBoomException 발생
	 * 
	 * @author 종로 501강의실 남지호
	 * @since 2026-03-27
	 */
	private void boom() {
		
		// 90%확률로 문제 
		// 10%확률로 우주대폭발
		
		int rand = (int)(Math.random() * 100 + 1);
		
		// rand == 1 ~ 100
		if(rand < 11) { // throw 개발자직접 예외를 발생
			throw new SwitchBoomException("우주대폭발발생스위치가바사삭");
		}
	}
	
	
	
	
	
}
