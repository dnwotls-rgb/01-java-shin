package ch08;

//2 ~9단 출력
//2 X 1 = 2 3 X 1 = 3 4 X 1 = 4...
//2 X 2 = 4 3 X 2 = 6 4 X 2 = 8....
//...
//2 X 9 = 18 3 X 9 = 27 4 X 9 = 36 ...
public class ForGugudanAllTest {
    public static void main(String[] args){
        for(int i =1; i<=9; i++){ //1 ~ 9 행
            for(int k=2; k<=9; k++){ //2 ~ 9 단
                System.out.printf("%d x %d = %d\t", k, i, k*i );
            }
            System.out.println();
        }
    }
}
