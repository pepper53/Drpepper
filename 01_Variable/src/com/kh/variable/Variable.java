package com.kh.variable;

public class Variable {
	public void 바지를저장하는기능() {
		String 옷장 = "긴바지";
		String 행거 = "반바지";
		System.out.println(행거);
	}

	
	public void findlunchMenu() {
		System.out.println("-- 변수를 사용하기 전 --");
		System.out.println("메뉴판 > ");
		System.out.println("1. 트리플치즈버거(15452)");
		System.out.println("2. 빅맥세트(8397)");
		System.out.println("3. 슈슈버거세트(9210)");
		
		System.out.println("트리플치즈버거 4개 주문");
		System.out.println(15452 * 4 + "원 입니다.");
		System.out.println("빅맥 9개 주문");
		System.out.println(8397 * 9 + "원 입니다.");
		System.out.println("슈슈버거세트 4개 주문");
		System.out.println(9870 * 4 + "원입니다.");
		System.out.println("----------------------");
		
		
		
		System.out.println("----------------------");
		System.out.println("변수를 사용해 봅시다!");
		String setOne = "KH아카데미표 슈슈버거 세트";
		int setOnePrice = 9800;
		String setTwo = "KH아카데미표 비크매크 세트";
		int setTwoPrice = 8800;
		
		System.out.println("메뉴판 > ");
		System.out.println(setOne + ", 가격 : " + setOnePrice);
		System.out.println(setTwo + ", 가격 : " + setTwoPrice);
		
		System.out.println(setOne + "를 10개 시켰습니다.");
		System.out.println((setOnePrice * 10) + "원 입니다.");
		System.out.println(setTwo + "를 5개 시켰습니다.");
		System.out.println((setTwoPrice * 5) + "원 입니다.");
	}
		
	
	public void declareVariable() {
			int Price;
			
			//변수는 자신이 선언된 {scope} 에서만 사용할 수 있음
			//식별자
			/*식별자를 만들 때 꼭 지켜야하는 규칙!
			 * 1.키워드는 식별자로 사용할 수 없음
			 * 2.공백은 포함 할 수 없음
			 * 3.대, 소문자 구분, 길이제한 없음
			 * 4.문자, 숫자, _, $ 포함할 수 있음
			 * 5.시작은 문자, _, $로만 시작 할 수 있음
			 * 
			 * - 개발자들끼리의 암묵적인 룰
			 * 1.영어만 사용가능
			 * 2.클래스 / 인터페이스 명명규칙
			 *   -첫 글자는 대문자로 표기
			 *   -연결된 단어들의 첫 글자도 대문자로 표기
			 *   -명사, 형용사를 서술적으로 연결해서 사용
			 *   
			 * - 변수 명명 규칙   
			 *  1. 명사적 의미를 갖게 만들어줌
			 *  2. 첫 글자를 소문자로 표기, 연결된 단어들의 첫글자를 대문자로 표기
			 *  
			 *  - 메소드 명명 규칙
			 *  1. 동사적 의미를 갖게 만들어줌
			 *  2.처 글자를 소문자로 표기, 연결된 단어들의 첫글자를 대문자로 표기
			 *  3. 메소드 식별자의 경우 식별자 뒤에 반드시 한 쌍의 "()"를 붙임
			 *  4. 메소드에는 일반적으로 _를 사용하지 않음
			 *  
			 *  - 상수 명명 규칙
			 *  1. 모든 문자를 대문자로 표기
			 *  2. 단어와 단어 사이를 _를 사용해서 구분한다.
			 *   */
			
			//변수에 값을 대입하고 출력하기 위해서는 선언 및 초기화 작업이 필요함!!
			
			//변수의 자료형
			//java의 기본자료형, 원시자료형(Primitive Type)
			
		    /*
		     * 1.논리자료형(눈리 값 : true /false)
		     */
			//변수선언 : 자료형 변수식별자;
			
			Boolean isTrue;
			//System.out.println(isTrue);
			isTrue = true;
			System.out.println(isTrue);
			isTrue = false;
			System.out.println(isTrue);
			
			
			/*
			 * 2. 숫자 자룡형
			 * 
			 * - 정수형
			 * 정수형에는 4가지 자료형이 존재함
			 * byte, short, int, long형이 있음
			 * int형 쓰자
			 * long형 사용할 때는 대입할 숫자뒤에 "L"을 붙임
			 * 
			 * - 실수형
			 * 실수형에는 2가지 자료형이 존재함
			 * Float, double(기본)형이 있음
			 * float형을 사용하기 위해서는 할당할 숫자 뒤에 "F"를 붙여야함
			 */
			
			//2-1 바이트형
			byte byteNumber = 1;     //1Byte
			short shortNumber = 2;   //2Byte
			int intNumber = 3;       //4Byte
			long longNumber = 4L;     //8Byte
			
			//2-2 실수형
			float floatNumber = 2.22F;    //4Byte
			double doubleNumber = 3.33;  //8Byte
			
			// 선언과 동시에 초기화
			// 변수값에 들어가는 명칭? 리터럴?
			
			//3. (단일)문자형
			char money = '돈'; // 2Byte
			// 단일문자에는 반~~~~~~드시 홑 따옴표를 붙여줍니다
			
			// 기본자료형 / 원시자료형 완
			
			//4. 문자열 : 참조자료형
			String str = "문자열"; //문자열은 반드시 쌍따옴표!
			
			System.out.println("논리자료형 : " + isTrue);
			System.out.println("정수자료형 : " + byteNumber);
			System.out.println("정수자료형 : " + intNumber);
			System.out.println("정수자료형 : " + shortNumber);
			System.out.println("정수자료형 : " + longNumber);
			System.out.println("실수자료형 : " + floatNumber);
			System.out.println("실수자료형 : " + doubleNumber);
			System.out.println("문자자료형 : " + money);
			System.out.println("문자열자료형 : " + str);
			
			//출력문의 종류
			//System.out.print
			//System.out.println 행바꿈
			//System.out.printf f는 format, 개행 안 함
			
			System.out.printf("논리자료형 : %b, 정수자료형 : %d \n", isTrue, intNumber);
			// %b : 논리타입
			// %d : 정수타입
			// %f : 실수타입
			// %c, %C : (단일)문자타입
			// %s, %S : 문자열
			
			System.out.printf("doubleNum 값 : %.1f", doubleNumber);
			
			int startYera = 1998;
			startYera = 2026;
			
			final int START_YEAR = 1998;
			
			
		  
			
			
			
			
			
			
			
	}
	public void Gameitem() {
				String setOne = "Redpotion";
						int setOnePrice = 500;
				String setTwo = "Bleupotion";
						int setTwoPrice = 1000;
				System.out.println(setOne + ", Gold : " + setOnePrice);
				System.out.println(setTwo + ", Gold : " + setTwoPrice);
				System.out.println(setOne + " 3ea order.");
				System.out.println((setOnePrice * 3) + "Gold.");
				System.out.println(setTwo + " 7ea order.");
				System.out.println((setTwoPrice * 7) + "Gold.");
				
				
				
				
				
				
						
				
			}
			
		
			
		}
			
		
		
	
		
		
		

