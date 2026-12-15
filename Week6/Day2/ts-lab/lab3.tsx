export {};

interface Book {
    id: number;
    title: string;
    author: string;
    price: number;
}

type UpdateBook = Partial<Book>;

let book: Book = { id: 1, title: "The Great Gatsby", author: "F. Scott Fitzgerald", price: 10 };
const u: UpdateBook = { price: 12 };

console.log("Original Book Price:", book.price);
book = { ...book, ...u };
console.log("Updated Book Price:", book.price);