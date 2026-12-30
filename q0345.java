class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int i = 0;
        int j = n-1;
        while (i<j) {
            if(arr[i]== 'a'|| arr[i]== 'e'|| arr[i]== 'i'|| arr[i]== 'o'|| arr[i]== 'u'|| arr[i]== 'A'|| arr[i]== 'E'|| arr[i]== 'I'|| arr[i]== 'O'|| arr[i]== 'U'){
                if(arr[j]== 'a'|| arr[j]== 'e'|| arr[j]== 'i'|| arr[j]== 'o'|| arr[j]== 'u'|| arr[j]== 'A'|| arr[j]== 'E'|| arr[j]== 'I'|| arr[j]== 'O'|| arr[j]== 'U'){
                    char ch = arr[i];
                    arr[i] = arr[j];
                    arr[j] = ch;
                    j--;
                    i++;
                }
                else j--;
            }
            else i++;
        }
        return new String(arr);
    }
}
