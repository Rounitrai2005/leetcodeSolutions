class Solution {
    public String reverse(String str) {
        StringBuilder sb = new StringBuilder();
        int j = str.length() - 1;
        while (j >= 0) {
            sb.append(str.charAt(j));
            j--;
        }
        return sb.toString();
    }
    public String reverseWords(String s) {
        String[] arr = s.trim().split("\\s+");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = reverse(arr[i]);
        }
        return String.join(" ", arr);
    }
}