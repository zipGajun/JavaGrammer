package alogo.Grammer;

public class TypeCasting {
    public static void main(String[] args) {
        /**
         * # 형변환
         * 1. toString
         * toString은 기본적으로 Object의 메소드임. 따라서 Wrapper 클래스는 toString 사용 가능함
         * 모든 Java 클래스는 Object 클래스를 상속하므로, 기본적으로 toString() 메서드를 사용할 수 있다
         */
        Integer inte = 100;
        System.out.println(inte.toString()); // 100

        Double doub = 12.34;
        System.out.println(doub.toString()); // 12.34

        Boolean bool = true;
        System.out.println(bool.toString()); // true

        // !참조타입과 달리, 원시타입의 문법은 다르다!
        char ch = 'a';
        System.out.println(Character.toString(ch)); // a

        long lo = Long.parseLong("1234567890123456789");
        System.out.println(lo); // 1234567890123456789

        // ### 문자 <-> 숫자
        Integer.parseInt("100");
        Integer.toString(100);
        int b = Integer.parseInt(10+"");

        // ### Type 확인하기
        String str1 = "123";
        int i1 = 123;
        System.out.println(str1.getClass().getSimpleName());
        System.out.println(((Object)i1).getClass().getSimpleName());
        // Sytem.out.println((object)i1.getClass().getSimpleName());
        // 이게 에러가 뜨는 이유는 형변환 보다 메서드 호출이 더 우선순위가 높기 때문이다

        // ### 진수 변환
        int decimalNumber = 25;

        // 10진수를 2진수로 변환
        String binary = Integer.toBinaryString(decimalNumber);
        System.out.println(binary); // 11001
        
        // 10진수를 8진수로 변환
        String octal = Integer.toOctalString(decimalNumber);
        System.out.println(octal); // 31

    }
}
