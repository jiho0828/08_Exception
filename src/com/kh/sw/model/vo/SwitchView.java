package com.kh.sw.model.vo;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.kh.sw.controller.SwitchController;
import com.kh.sw.exception.SwitchBoomException;

// View라는 이름이 달린 클래스 : 어쩔 수 없이 사용 ~
// 오로지 입력(Scanner) / 출력을 담당맨
public class SwitchView {
	private Scanner sc = new Scanner(System.in);
	SwitchController controller = new SwitchController();
	
	public void menu() {
		System.out.println(" 불 킬까 말까 ");
		while (true) {
			System.out.println("메뉴를 선택하거라 ");
			System.out.println("1. 스위치 누르기");
			System.out.println("2. 프로그램 종료");
			System.out.print(" > ");
			int menuNo = 0;

			try {
				menuNo = sc.nextInt();
			} catch (InputMismatchException e) {
				System.out.println("번호만 입력해라");
				continue;
			} finally {
				sc.nextLine(); // 남은 입력값 제거하기
			}
			switch (menuNo) {

			case 1: toggleSwitch(); break;
			case 2:
				System.out.println("다음에 또오시게나");
				sc.close();
				return;
			default:
				System.out.println("1번이랑 2번밖에 없다");

			}
		}
	}
		

	

	
	private void toggleSwitch() {
		
		
		// 스위치가 꺼져있는 상태면 스위치 키고 불 켜짐 출력
		
		// 스위치 켜져있으면 스위치 끄고 불 꺼짐 출력 
		
		boolean result = false;
		try {		
		  result = controller.toggleSwitch();
		} catch(SwitchBoomException e) {
			System.out.println("우주대폭팔");
			System.out.println("도망가십시오");
			return;
		} 

		if(result) {
			System.out.println("불이 켜졌단다");
		} else {
			System.out.println("불이 꺼졌단다");
		}
		
	}
		  	
	
}
	
	
	

	
	
	
	
	
	

