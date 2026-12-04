record sumCombo (int val1, int val2) {}
void main() throws IOException {
   ArrayList<String> treeRows = new ArrayList<>();
 
   File idsFile = new File("day3_input.txt");
   Scanner input = new Scanner(idsFile);
   while (input.hasNext()) {
    String line = input.nextLine();
    treeRows.add(line);
   }
   input.close();

  int total = countRombus(2, treeRows);
  IO.println(total);
}


int countRombus(int size, ArrayList<String> trees) {
   if (size > trees.size()) {
      return 0;
   } else {
    int count = 0; 
    ArrayList<sumCombo> sums = alltheSumCombos(size);
    
    for (sumCombo combo : sums) {
        for (int rows = 0; rows < trees.size(); rows++) {
        
            for (int cols = combo.val1(); cols < trees.size(); cols++) {
                if (rows + combo.val1() < trees.size() && rows + combo.val2() < trees.size() && cols + combo.val2() < trees.size() && cols - combo.val1() >= 0 
                      && rows + combo.val1() + combo.val2() < trees.size() && cols + combo.val2() - combo.val1() >= 0 && cols + combo.val2() - combo.val1() < trees.size()) {

            String tree1 = trees.get(rows).substring(cols, cols + 1);
            String tree2 = trees.get(rows + combo.val1()).substring(cols + combo.val2(), cols + combo.val2() + 1);
            String tree3 = trees.get(rows + combo.val2()).substring(cols - combo.val1(), cols - combo.val1() + 1);
            String tree4 = trees.get(rows + combo.val1() + combo.val2()).substring(cols + combo.val2() - combo.val1(), cols + combo.val2() - combo.val1() + 1);
            
            if (tree1.equals("#") && tree2.equals("#") && tree3.equals("#") && tree4.equals("#")) {
                count++;

            }
           }
        }
    }
    }
    return count + countRombus(size + 1, trees);
   }
}

ArrayList<sumCombo> alltheSumCombos(int num) {
    ArrayList<sumCombo> sums = new ArrayList<>();

    for(int count = 0; count < num; count++) {
        sums.add(new sumCombo(count, num - count));
    }
    return sums;
}
