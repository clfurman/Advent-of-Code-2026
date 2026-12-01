record InventoryCount(int id, int count) {}

void main() throws IOException {
   ArrayList<Integer> idNumbers = new ArrayList<>();
 
   File idsFile = new File("input_example.txt");
   Scanner input = new Scanner(idsFile);
   while (input.hasNext()) {
    String line = input.nextLine();
    idNumbers.add(Integer.parseInt(line));
   }
   input.close();

   ArrayList<InventoryCount> inventorySorted = sortInventory(idNumbers);
   
   InventoryCount id1 = findMin(inventorySorted);
   inventorySorted.remove(id1);
   IO.println(id1);

   InventoryCount id2 = findMin(inventorySorted);
   inventorySorted.remove(id2);
   IO.println(id2);

   InventoryCount id3 = findMin(inventorySorted);
   IO.println(id3);


   IO.println("Code: " + (id1.id() * id2.id() * id3.id()));
   
}

ArrayList<InventoryCount> sortInventory(ArrayList<Integer> ids) {
    ArrayList<InventoryCount> inventory = new ArrayList<>(); 
    boolean found = false;
    for (Integer x : ids) {
      for(int index = 0; index < inventory.size(); index++) {
        InventoryCount currentId = inventory.get(index);
        if (currentId.id() == x) {
           inventory.set(index, new InventoryCount(currentId.id(), currentId.count() + 1));
           found = true;
           index = inventory.size();
        }
      }
      if (!found) {
        inventory.add(new InventoryCount(x, 0));
      }
      found = false;
    }
    
   return inventory;
}

//Used for part 1
InventoryCount findMax (ArrayList<InventoryCount> sortedList) {
    InventoryCount maxId = sortedList.get(0);
    int max = maxId.count();
    for (InventoryCount idCount : sortedList) {
        if (idCount.count() > max) { 
            max = idCount.count();
            maxId = idCount;
        } 
    }
    return maxId;
}

//Used for part 2
InventoryCount findMin (ArrayList<InventoryCount> sortedList) {
    InventoryCount minId = sortedList.get(0);
    int min = minId.count();
    for (InventoryCount idCount : sortedList) {
        if (idCount.count() < min) { 
            min = idCount.count();
            minId = idCount;
        } 
    }
    return minId;
}

