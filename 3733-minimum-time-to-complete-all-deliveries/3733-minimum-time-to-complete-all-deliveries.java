class Solution {
 public long minimumTime(int[] d,int[] r){
 long l=0,h=4000000000L; long a=r[0],b=r[1]; while(b!=0){long t=a%b;a=b;b=t;} long lcm=(long)r[0]*r[1]/a;
 while(l<h){long m=l+(h-l)/2; if(m-m/r[0]>=d[0] && m-m/r[1]>=d[1] && m-m/lcm >= (long)d[0]+d[1]) h=m; else l=m+1;} return l;
 }
}