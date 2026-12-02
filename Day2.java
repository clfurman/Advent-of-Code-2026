
void main() throws IOException { 
   File idsFile = new File("day2_input.txt");
   Scanner input = new Scanner(idsFile);
   String val = "";
   while (input.hasNext()) {
    val = input.next();
   }
   IO.println("done reading");

   input.close();
   String step = "";
   int distance = 0; 
   String start = "r";

   val = reorderPattern(val);
  
   
   for (int valind = 0; valind < val.length(); valind++) {
      step = val.substring(valind, valind+1);
      distance += robotDistance(start, step);
      start = step;
      
   }
   IO.println("Total Distance: " + distance);
}

//for part 2
String reorderPattern(String code) {
    String reordered = "";
    String current = "r";
    while(code.length() > 0) {
        for(int ind = 0; ind < code.length(); ind++) {
            if (code.substring(ind, ind + 1).equals(current)) {
                reordered += code.substring(ind, ind + 1);
                code = code.substring(0, ind) + code.substring(ind + 1);
                ind--;
            }
        }
        current = nextLongest(current);

    }
    return reordered;
}

//for part 2
String nextLongest(String current) {
    String[] key = new String[] {"r", "o", "y", "g", "b", "v"};
    int max = 0; 
    String nextMax = "";
    for(String keyVal : key) {
        if (!keyVal.equals(current)) {
           int dist = robotDistance(current, keyVal);
           if(dist > max) {
              max = dist;
              nextMax = keyVal;
           }
        }
    }
    return nextMax;
}

int robotDistance(String start, String next) {
    String[] key = new String[] {"r", "o", "y", "g", "b", "v"};
    int step = 0;
    boolean found = false; 
    int startIndex = 0;
    for(int ind = 0; ind < key.length; ind++) {
        if (key[ind].equals(start)) {
            startIndex = ind;
        }
    }
    int nextInd = startIndex;
    while (!found) {
      if (nextInd + 1 == key.length) {
        nextInd = 0;
      }
      else {
        nextInd++;
      }
      step++;
      if (key[nextInd].equals(next)) {
        found = true;
      }
    }
    return step;
}
