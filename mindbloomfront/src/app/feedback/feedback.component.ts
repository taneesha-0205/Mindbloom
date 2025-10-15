import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgIf } from '@angular/common';

@Component({
  selector: 'app-feedback',
  standalone: true,
  imports: [FormsModule, NgIf],
  templateUrl: './feedback.component.html',
  styleUrls: ['./feedback.component.css']
})
export class FeedbackComponent {
  selectedRating: number = 0;
  name: string = '';
  message: string = '';
  showSuccessMessage: boolean = false;

  setRating(rating: number) {
    this.selectedRating = rating;
  }

  isStarSelected(star: number): boolean {
    return star <= this.selectedRating;
  }

  onSubmit() {
    if (this.selectedRating === 0) {
      alert('Please select a star rating ⭐');
      return;
    }

    console.log('Feedback submitted:', {
      rating: this.selectedRating,
      name: this.name,
      message: this.message
    });

    this.showSuccessMessage = true;

    // Reset form
    this.selectedRating = 0;
    this.name = '';
    this.message = '';

    setTimeout(() => {
      this.showSuccessMessage = false;
    }, 4000);
  }
}