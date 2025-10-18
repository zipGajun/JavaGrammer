package alogo.Grammer;

import java.util.Arrays;

//! https://yejin-code.tistory.com/55
public class StringGrammer {
     public static void main(String[] args) {
        /**
         * String은 한 번 만들어지면 문자 추가, 삭제가 불가하기에 StringBuilder를 사용하자
         * 
         */

        String str = "java";

        // ### 길이 반환
        System.out.println(str.length()); // 4

        // ### 빈 문자열 여부 확인
        System.out.println(str.isEmpty()); // false

        // ### 문자 찾기
        str.charAt(0); // 해당하는 인덱스의 문자 반환 -> j
        str.indexOf("a"); // 해당하는 문자의 인덱스 반환 -> 1
        str.lastIndexOf("a"); // 해당하는 문자의 마지막 인덱스 반환 -> 3

        // ### 문자 자르기
        str.substring(0,2); // 인덱스 0이상 2 미만의 문자열 반환 -> "ja"
        str.substring(2); // 인덱스 2부터 문자열 반환 -> "va"

        // ### 문자 치환 -> str 자체의 값은 바뀌지 않는다. (= 즉, 값 자체를 저장해야하면 다른 객체에 담아야 함)
        str.replace('a','i'); // 모든 [기존 문자], [바꿀 문자] -> "jivi"
        str.replaceAll(".", "/"); // [정규식],[바꿀문자] -> "////"
        str.replaceFirst("j","a"); // 첫번 째로 등장하는 [기존 문자], [바꿀 문자] -> "aava"
        // !정규표현식 활용
        /*
        🔢 2️⃣ 숫자 / 문자 관련
        패턴	설명	예시
        "\\d"	숫자(0~9)	"a1b2".replaceAll("\\d", "") → "ab"
        "\\D"	숫자가 아닌 것	"a1b2".replaceAll("\\D", "") → "12"
        "[^0-9]"	숫자 외의 문자 (\D와 동일)	"12a3".replaceAll("[^0-9]", "") → "123"
        "[^a-zA-Z]"	알파벳만 남기기	"abc123!".replaceAll("[^a-zA-Z]", "") → "abc"
        "[^a-z]"	소문자만 남기기	"aA1".replaceAll("[^a-z]", "") → "a"
        "[^A-Z]"	대문자만 남기기	"aA1".replaceAll("[^A-Z]", "") → "A"

        🧠 3️⃣ 특수문자 제거
        패턴	설명	예시
        "[^a-zA-Z0-9]"	알파벳+숫자만 남기기	"a@b#1$2".replaceAll("[^a-zA-Z0-9]", "") → "ab12"
        "\\p{Punct}"	모든 문장 부호 제거 (.,!? 등)	"Hi!!".replaceAll("\\p{Punct}", "") → "Hi"
        "[^가-힣]"	한글만 남기기	"안녕123abc".replaceAll("[^가-힣]", "") → "안녕"
         */
        String result = str.replaceAll("[0-9]", "#");
        String text = "a.b.c";
        System.out.println(text.replace(".", "-"));     // a-b-c
        System.out.println(text.replaceAll(".", "-"));  // ---
        // ➡️ replaceAll()에서는 "."이 정규식에서 **"모든 문자"**를 의미하기 때문에 전부 바뀐 것!

        // ### 문자 동일 여부 판단하기
        /**
         * Strgin은 reference 객체이기 때문에 '=' 으로 비교하면 주소값을 비교하게 된다.
         * 따라서 equals를 사용하자 (boolean type)
         */

        str.equals("java");

        // ### 문자 비교
        /**
         * str = jbva 면 0
         * str < jbva (사전순으로 str이 앞이면, str - jbva는 음수니까 ~) -1
         * str > jbva (사전순으로 str이 뒤이면, str = jbva는 양수니까 ~) 1
         * str과 jbva가 마지막 문자만 다르면, 마지막 문자의 사전순 차이 반환 -> 지금 보니까 끝 아니라도 사전순 반환해줌
         */
        str.compareTo("jbva"); // -1
        System.out.println(str.compareTo("java")); // 0

        // ### 문자 포함 여부 판단
        str.contains("ja");
    }
}
