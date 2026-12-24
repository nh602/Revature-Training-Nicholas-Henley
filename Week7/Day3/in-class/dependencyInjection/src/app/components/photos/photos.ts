import { Component, inject, signal } from "@angular/core";
import { Data } from "../../data";
import { CommonModule } from "@angular/common";

@Component({
  imports: [CommonModule],
  selector: "app-photos",
  styleUrl: "./photos.css",
  templateUrl: "./photos.html",
})
export class Photos {
  photos = signal<any[]>([]);
  private data = inject(Data);

  constructor() {
    this.data.getPhotos().subscribe((response) => {
      this.photos.set(response);
    })
  }
}
