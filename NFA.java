import java.util.*;

public class NFA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        String input = sc.nextLine();

        Map<String, Map<Character, Set<String>>> transitions = new HashMap<>();

        transitions.put("q0", new HashMap<>());
        transitions.put("q1", new HashMap<>());
        transitions.put("q2", new HashMap<>());

        transitions.get("q0").put('a', new HashSet<>(Arrays.asList("q0", "q1")));
        transitions.get("q0").put('b', new HashSet<>(Arrays.asList("q0")));

        transitions.get("q1").put('a', new HashSet<>(Arrays.asList("q1")));
        transitions.get("q1").put('b', new HashSet<>(Arrays.asList("q2")));

        transitions.get("q2").put('a', new HashSet<>(Arrays.asList("q2")));
        transitions.get("q2").put('b', new HashSet<>(Arrays.asList("q2")));

        String startState = "q0";
        Set<String> acceptStates = new HashSet<>(Arrays.asList("q2"));

        boolean accepted = simulateNFA(transitions, startState, acceptStates, input);
        System.out.println("Output: " + (accepted ? "Accepted" : "Rejected"));
    }

    public static boolean simulateNFA(Map<String, Map<Character, Set<String>>> transitions,
                                      String startState,
                                      Set<String> acceptStates,
                                      String input) {

        Set<String> currentStates = new HashSet<>();
        currentStates.add(startState);

        for (char symbol : input.toCharArray()) {
            if (symbol != 'a' && symbol != 'b') {
                return false;
            }

            Set<String> nextStates = new HashSet<>();
            for (String state : currentStates) {
                if (transitions.containsKey(state) && transitions.get(state).containsKey(symbol)) {
                    nextStates.addAll(transitions.get(state).get(symbol));
                }
            }
            currentStates = nextStates;
        }

        for (String state : currentStates) {
            if (acceptStates.contains(state)) {
                return true;
            }
        }
        return false;
    }
}
