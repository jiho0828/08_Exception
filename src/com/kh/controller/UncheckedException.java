package com.kh.controller;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UncheckedException {

	/*
	 * 프로그램 실행 시 발행사는 예외들
	 * 
	 * NullpointerException : 주소값이 있을거라고 객체를 참조했더니 null 값이 들어있을 경우 발생하는 에외
	 * ArrayIndexOutOfBoundsException : 배열의 부적절한 인덱스로 접근했을 때 발생하는 에외
	 * ArithmeticException : 나누기 연산을 0으로 나누면 발생하는 에외
	 * ClassCastExeption : 허용할 수 없는 형변환을 진행할 경우 발생하는 예외
	 * InputTypeMismatchException : 입력버퍼의 ㄱ밧이 자료형과 일치하지 않을 때 발생하는 예외
	 * 
	 * 개발자가 예측이 가능함
	 * 
	 * ClassCastException : 허용할 수 없는 형변환을 진행할 경우 발생하는 예외
	 */
	
	// ArithmeticException
	    public void divZero() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("나누기 해보거라");
		System.out.print("첫번째 정수를 입력해보거라 > ");
		
		int num1 = sc.nextInt();
		
		System.out.print("두번째 정수를 입력해보거라 > ");
		
		int num2 = sc.nextInt();
		if(num2 !=0) {
		System.out.println("연산결과 : " + (num1 / num2));
		} else {
			System.out.println("0 을 쓰면 되겠니 ???????");
		} 
		sc.close();
		
		// 예외처리 구문
		/*
		 * try ~ catch문 
		 * 
		 * try {
		 * 		(num1 / num2) 예외가 발생할 수도 있는 구문
		 * } catch(발생할예외클래스명 변수명) {
		 * 		해당 예외가 발생했을 때 실행할 구문 
		 * }
		 */
		
		try {
			System.out.println("연산 결과 : " + (num1 / num2));
			System.out.println("잘했단다 ~ ");
			
		} catch(ArithmeticException e) {
			System.out.println(" 두 번째 정수에 0을 넣으면 되겠냐");
		}
		sc.close();
		System.out.println("끝났다 집에가라");

	};
	
	public void code() {
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("메뉴 선택");
			System.out.println("1. 추가");
			System.out.println("2. 삭제");
			System.out.println("3. 종료");
			System.out.println("1 아님 2 선택");
			
			try {
			int menu = sc.nextInt();
			} catch(InputMismatchException e) {
				
			}
			
			
			int menu = sc.nextInt();
			
			sc.nextLine();
			
			System.out.println(menu + "선택했다");
	
		}
	}
	
	/*
	 * 오버로딩 -> 하나의 클래스 내부
	 * 
	 * 오버라이딩 -> 상속구조의 자식클래스에서 
	 */
	
	public int multiCatch() {
		
		Scanner sc = new Scanner(System.in);
		// 사용자에게 정수값을 하나 입력받아서
		// 100을 사용자가 입력한 정수값으로 나눈 결과를 출력
		
		System.out.print("정수를 입력하거라 > ");
		
		/*
		int num = sc.nextInt(); // 자료형이 int 아닌 값이 들어올 시
								// InputMismatchException이 발생
	
		System.out.println("결과 : " + (100 / num)); // num에 대입된 값이 0일시
													// ArithmeticException이 발생
		*/
		
		try {
			int num = sc.nextInt();
			//System.out.println("결과 : " + (100 / num));
			return (100 / num);
		} catch(InputMismatchException e) {
			System.out.println(" 숫자 입력 ");
			return 0;
		} catch(ArithmeticException e) {
			System.out.println(" 0 말고 정수 입력하라고 ");
			return 0;
		} finally {
			sc.close();
		}
}
	
	public void orderByCatch() {
		
			// 배열 
			
			// 사용자에게 정수값을 입력받아서
			// 입력받은 만큼의 크기를 가진 배열을 생성 및 할당하고
			// 이 배열의 100 번째 인덱스에 대입되어있는 기본값을 출력
		Scanner sc = new Scanner(System.in);
		System.out.print("정수 입력 > ");
		
		// InputMismatchException : 스캐너 메소드의 자료형과 일치하지 않는다면
		// ArithmeticException : 배열의 크기를 음수로 할당하려고 하면
		
		try {
		int size = sc.nextInt();
		int[] arr = new int[size];
		System.out.println(arr[100]);
		
		} catch(ArrayIndexOutOfBoundsException e) {	
			System.out.println("101이상이 정수값 어쩌구");
		} catch(RuntimeException e) {
			e.printStackTrace(); // 개발단계에서만 사용하거라
			System.out.println("정수입력안했니? 음수입력했니 ? 100보다 안크니 ?");
		} finally {
			sc.close();
		}
		
	}
	
	
	
	
	
	
	
	
}
	
	


