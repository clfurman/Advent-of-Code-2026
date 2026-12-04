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

   int totalSquares = countSquares(2, treeRows);
   IO.println(totalSquares);
   totalSquares += countRombusRight(2, treeRows);
   IO.println("Total Squares: " + totalSquares);
   totalSquares += countRombusLeft(2, treeRows);
   IO.println("Total squares: " + totalSquares);
}

int countSquares(int size, ArrayList<String> trees) {
   if (size > trees.size()){
      return 0;
   } else {
    int count = 0; 
    for (int ind = 0; ind <= trees.size() - size; ind++) {
        String topRow = trees.get(ind);
        String bottomRow = trees.get(ind + size - 1);
        
        for(int colInd = 0; colInd <= trees.size() - size; colInd++) {
            String tree1 = topRow.substring(colInd, colInd + 1);
            String tree2 = topRow.substring(colInd + size - 1, colInd + size);
            String tree3 = bottomRow.substring(colInd, colInd + 1);
            String tree4 = bottomRow.substring(colInd + size - 1, colInd + size);
            
            if (tree1.equals("#") && tree2.equals("#") && tree3.equals("#") && tree4.equals("#")) {
                count++;
            }
        }
    }
    return count + countSquares(size + 1, trees);
   }
}

//for part 2

int countRombusRight(int size, ArrayList<String> trees) {
   if (size > trees.size()) {
      return 0;
   } else {
    int count = 0; 
    ArrayList<sumCombo> sums = allSumCombos(size);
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
    return count + countRombusRight(size + 1, trees);
   }
}
//for part 2
int countRombusLeft(int size, ArrayList<String> trees) {
   if (size > trees.size()) {
      return 0;
   } else {
    int count = 0; 
    ArrayList<sumCombo> sums = allSumCombos(size);

    for (sumCombo combo : sums) {
  
        for (int rows = 0; rows < trees.size(); rows++) {

            for (int cols = combo.val1(); cols < trees.size(); cols++) {

              //check out of bounds and duplicate if val1 and val2 are the same. They are counted in countRombusLeft. Yes, that's Ugly
                if (combo.val1() != combo.val2() && rows + combo.val1() < trees.size() && rows + combo.val2() < trees.size() && cols - combo.val2() >= 0 && cols + combo.val1() < trees.size() 
                      && rows + combo.val1() + combo.val2() < trees.size() && cols - combo.val2() + combo.val1() >= 0 && cols - combo.val2() + combo.val1() < trees.size()) {

            String tree1 = trees.get(rows).substring(cols, cols + 1);
            String tree2 = trees.get(rows + combo.val1()).substring(cols - combo.val2(), cols - combo.val2() + 1);
            String tree3 = trees.get(rows + combo.val2()).substring(cols + combo.val1(), cols + combo.val1() + 1);
            String tree4 = trees.get(rows + combo.val1() + combo.val2()).substring(cols - combo.val2() + combo.val1(), cols - combo.val2() + combo.val1() + 1);
            
            if (tree1.equals("#") && tree2.equals("#") && tree3.equals("#") && tree4.equals("#")) {
                count++;
  
            }
           }
        }
    }
    }
    return count + countRombusLeft(size + 1, trees);
   }
}


ArrayList<sumCombo> allSumCombos(int num) {
    ArrayList<sumCombo> sums = new ArrayList<>();

    for(int count = 1; count <= num / 2; count++) {
        sums.add(new sumCombo(count, num - count));
    }
    return sums;
}
