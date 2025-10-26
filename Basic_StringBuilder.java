package alogo.Grammer;

public class Basic_StringBuilder {
    public static void main(String[] args) {
        /**
         * StringBuilder은 String과 달리 값을 계속 변경할 수 있다.
         * 
         */
        StringBuilder sb = new StringBuilder();

        //# 문자열 추가
        sb.append("java");

        //# 특정 인덱스에 문자 삽입
        sb.insert(2,"i"); // 2번 인덱스에 문자 삽입
        System.out.println(sb); // jaiva;

        //# 특정 범위 문자열 삭제
        sb.delete(0, 1); // 0~1 문자열 삭제
        System.out.println(sb); // aiva

        //# 특정 인덱스의 문자열 삭제
        sb.deleteCharAt(0); // 0번 인덱스 문자열 삭제
        System.out.println(sb); // iva

        //# 특정 인덱스의 문자를 변경
        sb.setCharAt(0, 'j'); // 특정 인덱스의 '문자 하나'만 변경하는거라 큰따옴표 쓰면 에러남
        System.out.println(sb); // jva

        //# 문자열 뒤집기
        sb.reverse(); // "avj"

        //# 문자열 절대길이 줄이기(자르기)
        sb.setLength(2);
        System.out.println(sb); // "av"

        //# 문자열 절대길이 늘리기
        sb.setLength(4);
        System.out.println(sb); // "av  " -> 나머진 공백으로 채워짐

        //# 타입 변경 (StringBuilder -> String)
        sb.toString();
    }
}
