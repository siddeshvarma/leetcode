class Solution {
    public int longestSubstring(String s, int k) {
        
        int ans=0;
        //int[] arr=new int[26];
        //Arrays.fill(arr,0);
        // while(j<s.length()){
        //     int index=s.charAt(j)-'a';
        //     arr[index]++;
        //     boolean check=false;
        //     for(int z=0;z<26;z++){
        //         if(arr[z]>=k){
        //             check=true;
        //         }
        //         else{    
        //             if(arr[z]!=0){
        //                 check=false;
        //                 break;
        //             }     
        //         }
        //     }
        //     if(check){
        //         ans=Math.max(ans,(j-i)+1);
        //     }
        //     j++;
        // }return 1;

        for(int i=0;i<s.length();i++){
            int[] arr=new int[26];
            //arr[s.charAt(i)-'a']++;
            for(int j=i;j<s.length();j++){
                arr[s.charAt(j)-'a']++;
                    boolean check=false;
                    for(int z=0;z<26;z++){
                        if(arr[z]>=k){
                            check=true;
                        }
                        else{    
                        if(arr[z]!=0){
                            check=false;
                            break;
                            }     
                        }
                }
                if(check){
                    ans=Math.max(ans,(j-i)+1);
                }
            }
        }return ans;
    }
}