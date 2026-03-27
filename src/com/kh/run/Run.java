package com.kh.run;

import com.kh.controller.UncheckedException;

public class Run {

	public static void main(String[] args) {
		/*
		 * 에러(Error) 
		 * 
		 * - 시스템에러 : 컴퓨터의 오작동으로 발생하는 에러
		 * 				-> 심각맨 소스코드로 해결이 안대맨
		 * 
		 * - 컴파일에러 : 프로그램 실행 전 소스코드상에서 문법적인 문제로 발생하는 에러
		 * 				-> 소스코드를 수정해라 (빨간줄)
		 * 
		 * - 런타임에러 : 프로그램 실행 중 발생하는 에러 문법적으로 문제 제로
		 * 				-> 사용자가 개발자가 의도한대로 입력값을 넣어주지않을 가능성이 높쥐만
		 * 				-> 개발자가 이런상황을 미리 예측맨 해서 처리해주기
		 * 
		 * - 로지컬에러 : 소스코드 상 문제 없음 실행했을 때도 문제 없이 잘 돌아감
		 * 				-> 의도와는 다르게 동작맨
		 * 
		 * *
		 * 
		 */
		
		UncheckedException ue = new UncheckedException();
		ue.divZero();
		
		
	}
}
