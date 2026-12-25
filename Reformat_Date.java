class Solution {
    // int date(String date){
    //     int d=0;
    //     for(int i=0;i<2;i++){
    //         char c=date.charAt(i);
    //         d=d*10+c;
    //     }
    //     return d;
    // }
    // int month(String date){}
    // int year(String year){}
    private String getMonth(String s) {
        switch(s) {
            case "Jan": return "01";
            case "Feb": return "02";
            case "Mar": return "03";
            case "Apr": return "04";
            case "May": return "05";
            case "Jun": return "06";
            case "Jul": return "07";
            case "Aug": return "08";
            case "Sep": return "09";
            case "Oct": return "10";
            case "Nov": return "11";
            default: return "12";
        }
    
    }
    public String reformatDate(String date) {
        String[] d = date.split(" ");
        return d[2] + "-" +
            getMonth(d[1]) + "-" +
            (d[0].length() == 3 ? "0" + d[0].substring(0, 1) : d[0].substring(0, 2));
    }
}
