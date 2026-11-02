package Patterns;

public class EasyPatterns {
    public static void main(String[] args){
//        RectangularStarPattern(4);
//        RightAngledTrianglePattern(4);
//        RightAngledNumberPyramid(5);
//        RightAngledNumberPyramidII(5);
//        InvertedRightPyramid(5);
//        InvertedNumberedRightPyramid(5);
    }
    static void RectangularStarPattern(int n){
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void RightAngledTrianglePattern(int n){
        for(int i = 0; i < n; i++){
            for(int j = 0; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void RightAngledNumberPyramid(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    static void RightAngledNumberPyramidII(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
    static void InvertedRightPyramid(int n){
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n - i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void InvertedNumberedRightPyramid(int n){
        for(int i = 0; i <= n; i++){
            for(int j = 1; j <= n - i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
