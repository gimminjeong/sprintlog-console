/*
 * 형변환 연습 파일 — 정수 나눗셈, 형변환 위치, 소수점 버림, 자동 변환.
 */
public class CastingPractice {
    public static void main(String[] args) {
        int studied = 90;
        int goal = 120;
        System.out.println("90 / 120 = " + (studied / goal));
        System.out.println("(double) 90 / 120 = " + ((double) studied / goal));
        System.out.println("(double) (90 / 120) = " + ((double) (studied / goal)));
        System.out.println("(int) 3.99 = " + (int) 3.99);
        long widened = studied;
        System.out.println("int → long 자동 변환: " + widened);
    }
}