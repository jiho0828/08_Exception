package com.kh.sw.exception;

/**
 * 이 예외 클래스는 RuntimeException 을 상속받아 구현하고 있으며
 * 스위치를 눌렀을때 10%확률로 폭발이 일어나기 때문에 예외를 발생시키려고 구현
 * 
 * @author 종로 501강의실 남지호
 * @since 2026-03-27
 */
public class SwitchBoomException extends RuntimeException {
// Alt Shift j
	
	public SwitchBoomException() {
		super();
	}
	
	public SwitchBoomException (String msg){
		super(msg);
	}
}
