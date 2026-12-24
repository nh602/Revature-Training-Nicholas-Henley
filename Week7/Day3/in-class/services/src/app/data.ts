import { Service } from '@angular/core';

@Service()
export class Data {
    getEmployees() {
        return [
            { id: 1, name: 'John Doe', position: 'Developer' },
            { id: 2, name: 'Jane Smith', position: 'Designer' },
            { id: 3, name: 'Mike Johnson', position: 'Manager' },
            { id: 4, name: 'Emily Davis', position: 'QA Engineer' },
            { id: 5, name: 'Sarah Wilson', position: 'Product Manager' }
        ];
    }
}
