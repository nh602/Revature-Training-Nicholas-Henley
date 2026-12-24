import { Component, inject, signal } from "@angular/core";
import { Data } from "../../data";
import { CommonModule } from "@angular/common";

@Component({
  imports: [CommonModule],
  selector: "app-posts",
  styleUrl: "./posts.css",
  templateUrl: "./posts.html",
})
export class Posts {
  posts = signal<any[]>([]);
  private data = inject(Data);

  constructor() {
    this.data.getPosts().subscribe((response) => {
      this.posts.set(response);
    })
  }
}
