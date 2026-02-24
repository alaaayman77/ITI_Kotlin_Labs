import java.util.Random


fun main(){
    val random = Random()
    val number = IntArray(100) {
        random.nextInt(1, 101);
    }
  for(num in number){
      if(num <= 10){
          println(num)
      }
  }
}