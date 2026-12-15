export {};

interface LibraryItem {
    id: number;
    title: string;
    author: string;
    copies: number;
    isbn?: string;
}

// Derived types: NewItem, ItemUpdate, ItemSummary, CatalogRecord
type NewItem = Omit<LibraryItem, 'id'>;
type ItemUpdate = Partial<NewItem>;
type ItemSummary = Pick<LibraryItem, 'title' | 'author'>;
type CatalogRecord = Readonly<Required<LibraryItem>>;

// Loan tuple type
type loan = [itemId: number, borrower: string, days: number];

const inventory: LibraryItem[] = [];
let nextId = 1;

// addItem(item: NewItem): LibraryItem
function addItem(item: NewItem): LibraryItem {
    const newItem: LibraryItem = { ...item, id: nextId++ };
    inventory.push(newItem);
    return newItem;
}
// updateItem(id:number, changes: ItemUpdate)
function updateItem(id: number, changes: ItemUpdate): LibraryItem | undefined {
    const item = inventory.find(item => item.id === id);
    if (item) {
        Object.assign(item, changes);
    }
    return item;
}

// getField(item, key) // uses keyof LibraryItem
function getField<K extends keyof LibraryItem>(item: LibraryItem, key: K): LibraryItem[K] {
    return item[key];
}

// Add items and print inventory
const item1 = addItem({ title: 'The Great Gatsby', author: 'F. Scott Fitzgerald', copies: 3, isbn: '9780743273565' });
const item2 = addItem({ title: '1984', author: 'George Orwell', copies: 3 });

console.log('Inventory:\n1.', inventory[0], '\n2.', inventory[1]);

// update copies of second book to 5
updateItem(item2.id, { copies: 5 });

// print 2 loans with destructuring
/*
Loans:
Amit borrowed "Clean Code" for 14 days
Priya borrowed "Refactoring" for 7 days
*/
const loan1: loan = [item1.id, 'Alice', 14];
const loan2: loan = [item2.id, 'Bob', 7];

const [itemId1, borrower1, days1] = loan1;
const [itemId2, borrower2, days2] = loan2;

console.log(`Loans:\n${borrower1} borrowed "${getField(inventory.find(item => item.id === itemId1)!, 'title')}" for ${days1} days\n${borrower2} borrowed "${getField(inventory.find(item => item.id === itemId2)!, 'title')}" for ${days2} days`);

// print a read only catalog record (use "N/A" for a missing ISBN)
/*
Catalog Record: 2 | Refactoring | ISBN: N/A
*/
const catalogRecord: CatalogRecord = {
    id: item2.id,
    title: item2.title,
    author: item2.author,
    copies: item2.copies,
    isbn: item2.isbn ?? 'N/A'
};

console.log(`Catalog Record: ${catalogRecord.id} | ${catalogRecord.title} | ISBN: ${catalogRecord.isbn}`);