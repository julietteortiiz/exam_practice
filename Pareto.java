import java.util.ArrayList;

public class Pareto {

    public static int[] front(boolean[][] covered){


        ArrayList<Integer> track = new ArrayList<>();
        int numTests = covered.length;
        int tot = numTests;
        for (int index = 0; index < numTests; index++){
            track.add(1);
        }

        //For each test, see if there is a test that dominates it,
        //if yes, remove from result
        for (int i = 0; i < numTests; i++){
            boolean[] curr = covered[i];
            int numBranches = curr.length;
            boolean removed = false;


            for (int j = 0; j < numTests; j++){
                if (i == j || track.get(j) == -1){
                    continue;
                }
                if (removed == true){
                    continue;
                }
                boolean[] other = covered[j];
                int extraBranches = 0;
                boolean covers = true;

                //compare each branch for current and other test
                for (int b = 0; b < numBranches; b++){
                    //First: They both cover a branch
                    if (curr[b] == true && other[b] == false){
                        covers = false;
                    } 
                    if (curr[b] == false && other[b] == true){
                        extraBranches += 1;
                    }
                }

                //check if test dominates
                if (extraBranches > 0 && covers == true){
                    track.set(i, -1);
                    tot -= 1;
                    removed = true;
                }

            }
        }

        int[] result = new int[tot];
        int a = 0;
        for (int w = 0; w < numTests; w++){
            if (track.get(w) == 1){
                result[a] = w;
                a += 1;
            }
            
        }

        return result;

    }
}