//package camp2025;
//
//import java.util.*;
//import java.io.*;
//
//public class ProblemF{
//    static class Pair{
//        public int a,val;
//        public Pair(int a, int val){
//            this.a = a;
//            this.val =
//        }
//    }
//    static PriorityQueue<Pair>pq = new PriorityQueue<>();
//    static StringBuilder sb = new StringBuilder();
//    public static void Main(String[] args) throws IOException{
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        int n = Integer.parseInt(br.readLine());
//
//        List<Integer>[] lists = new ArrayList[n+1];
//        for (int i = 0; i < n+1; i++) {
//            lists[i] = new ArrayList<>();
//        }
//        for (int i = 1; i < n; i++) {
//            StringTokenizer st = new StringTokenizer(br.readLine());
//            int n2 = Integer.parseInt(st.nextToken());
//            for (int j = 0; j < n2; j++) {
//                lists[i].add(Integer.parseInt(st.nextToken()));
//            }
//        }
//        boolean[]check = new boolean[n+1];
//        Stack<Integer>stack = new Stack<>();
//        stack.push(1);
//
//        while (!stack.isEmpty()){
//
//            int cur = stack.pop();
//
//            check[cur] = true;
//
//            for (int i = 1; i < n+1; i++) {
//                if (lists[i].contains(val)){
//                    System.out.println(i + " " + cur);
//                    check[i] = true;
//                    lists[i].poll();
//                    sb.append(cur).append(" ").append(i).append(" ").append(val).append("\n");
//                    stack.push(i);
//                    break;
//                }
//            }
//        }
////        for (int i = 1; i < n+1; i++) {
////            if (!check[i]){
////                System.out.println("impossible");
////                return;
////            }
////        }
//        System.out.println(sb.toString().trim());
//    }
//}