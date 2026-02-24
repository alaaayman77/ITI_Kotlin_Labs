

open class LibraryItem(val ISBN:String,val title:String , val publication : String , val pages: Int ){
    var available : Boolean = true
    fun isAvaliable(): Boolean{
        return available
    }
}

class Book( ISBN: String, title: String,  publication: String, pages: Int) :
    LibraryItem(ISBN, title, publication, pages)
class Magazine( ISBN: String, title: String,  publication: String, pages: Int) :
    LibraryItem(ISBN, title, publication, pages)
class Journal( ISBN: String, title: String,  publication: String, pages: Int) :
    LibraryItem(ISBN, title, publication, pages)


open class Person(val id : Int , val name : String)

class User(id: Int, name: String, val job: String) : Person(id, name)
class Librarian(id: Int, name:String, val password: String) : Person(id ,name)


class LibraryDataBase(val librarian: Librarian) {

    private val books = mutableListOf<Book>()
    private val users = mutableListOf<User>()
    private val borrowedBooks = mutableMapOf<Book, User>()


    fun addBook(book: Book) {
        books.add(book)
        println("Book added successfully.")
    }

    fun addUser(user: User) {
        users.add(user)
        println("User added successfully.")
    }


    fun viewAvailableBooks() {
        println("\nAvailable Books:")
        books.filter { it.available }.forEach {
            println("${it.title} - ISBN: ${it.ISBN}")
        }
    }


    fun viewUsers() {
        println("\nUsers:")
        users.forEach {
            println("ID: ${it.id} | Name: ${it.name} | Job: ${it.job}")
        }
    }


    fun searchForBook(title: String): Book? {
        return books.find { it.title.equals(title, ignoreCase = true) }
    }


    fun lendBook(bookTitle: String, userId: Int) {

        val book = searchForBook(bookTitle)
        val user = users.find { it.id == userId }

        if (book == null) {
            println("Book not found.")
            return
        }
        if ( user == null) {
            println("User not found.")
            return
        }

        if (!book.available) {
            println("Book is already borrowed.")
            return
        }

        book.available = false
        borrowedBooks[book] = user

        println("${user.name} borrowed ${book.title}")
    }


    fun receiveBook(bookTitle: String) {

        val book = borrowedBooks.keys.find {
            it.title.equals(bookTitle, true)
        }

        if (book != null) {
            book.available = true
            borrowedBooks.remove(book)
            println("Book returned successfully.")
        } else {
            println("Book not found.")
        }
    }


    fun viewBorrowedBooks() {
        println("\nBorrowed Books:")

        if (borrowedBooks.isEmpty()) {
            println("No borrowed books.")
            return
        }

        borrowedBooks.forEach { (book, user) ->
            println("${book.title} borrowed by ${user.name}")
        }
    }
}
fun main(){
    val librarian = Librarian(1, "Alaa", "1234")
    val db = LibraryDataBase(librarian)
    val u1 = User(1, "Ahmed", "Engineer")
    val u2 = User(2, "Sara", "Doctor")
    val u3 = User(3, "Omar", "Student")
    db.addUser(u1)
    db.addUser(u2)
    db.addUser(u3)
    val b1 = Book("111", "Kotlin Basics", "JetBrains", 300)
    val b2 = Book("222", "Android Development", "Google", 450)
    val b3 = Book("333", "Data Structures", "MIT", 500)
    db.addBook(b1)
    db.addBook(b2)
    db.addBook(b3)
    db.lendBook("Kotlin Basics", 1)
    db.lendBook("Android Development", 2)



    while (true) {
        println(
            """
            ===== Library Menu =====
            1. Add Book
            2. Add User
            3. View Available Books
            4. View Users
            5. Borrow Book
            6. Return Book
            7. View Borrowed Books
            8. Search Book
            0. Exit
        """
        )

        when (readln().toInt()) {
            1 -> {
                print("Title: ")
                val title = readln()

                print("ISBN: ")
                val isbn = readln()

                print("Publication: ")
                val pub = readln()

                print("Pages: ")
                val pages = readln().toInt()

                db.addBook(Book(isbn, title, pub, pages))
            }

            2 -> {
                print("User Name: ")
                val name = readln()

                print("ID: ")
                val id = readln().toInt()

                print("Job: ")
                val job = readln()

                db.addUser(User(id, name, job))
            }

            3 -> db.viewAvailableBooks()

            4 -> db.viewUsers()

            5 -> {
                print("Book Title: ")
                val title = readln()

                print("User ID: ")
                val id = readln().toInt()

                db.lendBook(title, id)
            }

            6 -> {
                print("Book Title: ")
                val title = readln()
                db.receiveBook(title)
            }

            7 -> db.viewBorrowedBooks()

            8 -> {
                print("Enter title: ")
                val title = readln()

                val book = db.searchForBook(title)

                if (book != null)
                    println("Found: ${book.title}")
                else
                    println("Not found")
            }

            0 -> return
        }
    }
}