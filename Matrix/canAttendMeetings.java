// 72. Meeting Rooms
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class canAttendMeetings{
    public static boolean canAttend(int[][] intervals){
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        for(int i = 1;i < intervals.length; i++){
            if(intervals[i][0] < intervals[i - 1][1]) return false;
        }
        return true;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the row : ");
        int row = scan.nextInt();
        int cols = 2;
        System.out.println("Enter the Matirx :");
        int[][] intervals = new int[row][cols];
        for(int i = 0;i < intervals.length; i++){
            for(int j = 0;j < intervals[i].length; j++){
                 intervals[i][j] = scan.nextInt();
            }
        }
        boolean result = canAttend(intervals);
        System.out.println(result);
    }
}