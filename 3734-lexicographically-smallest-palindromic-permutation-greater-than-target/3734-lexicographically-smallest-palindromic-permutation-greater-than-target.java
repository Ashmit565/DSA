class Solution {
 public String lexPalindromicPermutation(String s,String target){
 int[] c=new int[26]; for(char ch:s.toCharArray())c[ch-'a']++; String mid=""; int odd=0; for(int j=0;j<26;j++){if(c[j]%2==1){odd++;mid=""+(char)('a'+j);}c[j]/=2;} if(odd>1)return "";
 int h=s.length()/2; StringBuilder p=new StringBuilder(); int i=0; while(i<h && c[target.charAt(i)-'a']>0){c[target.charAt(i)-'a']--;p.append(target.charAt(i));i++;}
 if(i==h){String v=build(p,mid);if(v.compareTo(target)>0)return v; i--;if(i<0)return "";c[p.charAt(i)-'a']++;p.setLength(i);}
 for(;i>=0;i--){for(int j=target.charAt(i)-'a'+1;j<26;j++){if(c[j]>0){p.append((char)('a'+j));c[j]--;for(int k=0;k<26;k++)while(c[k]-->0)p.append((char)('a'+k));return build(p,mid);}} if(i>0){c[p.charAt(i-1)-'a']++;p.setLength(i-1);}}return "";
 }
 private String build(StringBuilder p,String mid){return p.toString()+mid+new StringBuilder(p).reverse();}
}