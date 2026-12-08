class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        // int notea=0,count1st=0,count0st=0,count1sw=0,count0sw=0;
        // for(int i=0;i<students.length;i++)
        // {
        //     if(students[i]==1)count1st++;
        //     // else if(students[i]==0) count0st++;
        //     if(sandwiches[i]==1)count1sw++;
        //     // else if(sandwiches[i]==0)count0sw++;
        // }
        // // if(count1st!=count1sw)return count1st-count1sw;
        // // if(count0st!=count0sw)return count0sw-count0st;
        // // return Math.abs(count1-count0);
        // return Math.abs(count1st-count1sw);
        // // return 0;
        int count1st = 0, count0st = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] == 1)
                count1st++;
            else
                count0st++;
        }

        for (int i = 0; i < sandwiches.length; i++) {
            if (sandwiches[i] == 1) {
                if (count1st == 0)
                    return count0st;
                count1st--;
            } 
            else {
                if (count0st == 0)
                    return count1st;
                count0st--;
            }
        }

        return 0;
    }
}
