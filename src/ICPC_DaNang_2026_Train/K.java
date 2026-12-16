import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class K {
    record Match(String nameA, String nameB, String winner){}
    record QueryMatch(String nameA, String nameB){}
    
    static class Node {
        Node parent;
        int round;
        Node(int round) {
            this.round = round;
        }
    }
    
    public static String getWinner(String nameA, String gp1, String gp2, String nameB){
        if (gp1.contains("(")){
            String[] split1 = gp1.split("\\(");
            int p1 = Integer.parseInt(split1[1].substring(0, split1[1].length()-1));
            
            String[] split2 = gp2.split("\\(");
            int p2 = Integer.parseInt(split2[1].substring(0, split2[1].length()-1));
            
            return p1 > p2 ? nameA : nameB;
        } else {
            return Integer.parseInt(gp1) > Integer.parseInt(gp2) ? nameA : nameB;
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
        List<Match> lst = new ArrayList<>();
        Map<String, Integer> winCount = new HashMap<>();
        Set<String> allTeams = new HashSet<>();
        
        int totalMatches = (1 << n) - 1;
        for (int i = 0; i < totalMatches; i++) {
            st = new StringTokenizer(br.readLine());
            
            String name1 = st.nextToken();
            String gp1 = st.nextToken();
            st.nextToken();
            String gp2 = st.nextToken();
            String name2 = st.nextToken();
            
            String winner = getWinner(name1, gp1, gp2, name2);
            lst.add(new Match(name1, name2, winner));
            
            winCount.put(winner, winCount.getOrDefault(winner, 0) + 1);
            allTeams.add(name1);
            allTeams.add(name2);
        }
        
        List<QueryMatch> lstQuery = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            lstQuery.add(new QueryMatch(st.nextToken(), st.nextToken()));
        }
        
        Map<String, Node> leaves = buildBinaryTree(lst, winCount, allTeams);
        
        for (QueryMatch qm : lstQuery) {
            System.out.println(query(qm.nameA(), qm.nameB(), leaves));
        }
    }
    
    private static int query(String teamA, String teamB, Map<String, Node> leaves) {
        Node a = leaves.get(teamA);
        Node b = leaves.get(teamB);
        
        while (a != b) {
            if (a.round < b.round) {
                a = a.parent;
            } else if (b.round < a.round) {
                b = b.parent;
            } else {
                a = a.parent;
                b = b.parent;
            }
        }
        return a.round;
    }
    
    public static Map<String, Node> buildBinaryTree(List<Match> lst, Map<String, Integer> winCount, Set<String> allTeams) {
        Map<String, Node> leaves = new HashMap<>();
        Map<String, Node> activeNodes = new HashMap<>();
        
        for (String team : allTeams) {
            Node leaf = new Node(0);
            leaves.put(team, leaf);
            activeNodes.put(team, leaf);
        }
        
        lst.sort(Comparator.comparingInt(m -> Math.min(
                winCount.getOrDefault(m.nameA(), 0),
                winCount.getOrDefault(m.nameB(), 0)
        )));

        for (Match match : lst) {
            int round = Math.min(
                    winCount.getOrDefault(match.nameA(), 0),
                    winCount.getOrDefault(match.nameB(), 0)
            ) + 1;
            
            Node parentNode = new Node(round);
            
            Node nodeA = activeNodes.get(match.nameA());
            Node nodeB = activeNodes.get(match.nameB());
            
            nodeA.parent = parentNode;
            nodeB.parent = parentNode;
            
            activeNodes.put(match.winner(), parentNode);
        }
        
        return leaves;
    }
}