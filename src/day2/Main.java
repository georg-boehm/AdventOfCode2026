package day2;

public class Main {
    public static void main(String[] args) {
        String waypoints = "roygbv";
        String sortOrder = "rvbgyo";
        String program = "ooybrovvorvbvrvbobbybovorvyvvbbrrbboobovvvyvbvvvvvyovyoboboyoobobvovyrrybvvobvyvvobryovyvyooovyybvooyyobyorvvvvovoyvvbboyyoobrvrvobryrvooooyvroyoryvbbobbryvrbvbvvovroboyyyrbyoovrvvvyovbyvvobovbvbvrovorbrvyovovybyvvyovvbvrbbybvoovooobvyvbvoovroyvbvbrvvorbyovrbyvbyyvborrooboovyyyybyvvyovvovoorooyovvbbyyvyyvvrvbbvvbyyyryvyoyvvvvyvbvvyorrovvvyovovbyroobvryovvbbvovoobvrvvobbbroyvvooyrovyyvobbboovbovvyobvrovvbvbvbvovoborybybobvyboyryrovrovboovbvybvvbvovobvyyyovrvvboboyyvvrorbrbbrrovvyvyyroyrrvovrbvyvoooovyboovryvvoybrvvobbvobyoooobbbvrobvyyyvvvvyvvyybvoyoyovorooovovrvyvbvvvoyrooovbboyovryrvboyvvbrbvovbyyoyovvyvvyobvvyovyvvvvbvvyrovvobyvobrbvrvbyybbyvyvovyyyorvbovyyvbvoroyorbboyrobvroyovvyyrovvovorvvyvoyoovovvybobovrvvovorborvvryrbvvryyvvvrybybvoyvyovybyvyrboyyvrrbvvrovvorvrvybbbyvobbrovvvvvrvvbvrboyryryoovrovyooybyorrooorovyyvbvyobovyvovvoooyoyvvvvobvvvvvvobvyybbbyvyyyvoovvyyvbbrbybbvoyvrooobvorbooobrvvorbvbovroyvrvvbvvbvbrr";

        StringBuilder sb = new StringBuilder(program.length());
        for (char w : sortOrder.toCharArray()) {
            for (char c : program.toCharArray()) {
                if (c == w) sb.append(c);
            }
        }
        String sorted = sb.toString();
        int total = 0;
        int position = 0;
        for (int i = 0; i  < sorted.length(); i++) {
            int next = waypoints.indexOf(sorted.charAt(i)); // e.g. 'o' -> 1
            if (position == next) total += 6;
            else if (position < next) {
                total += next - position;
            } else {
                int n = waypoints.length() - position;
                total += n + next;
            }
            position = next;
        }
        System.out.println(total);
    }
}
