import { Component } from '@angular/core';

@Component({
  selector: 'app-moodcount',
  templateUrl: './moodcount.component.html',
  styleUrls: ['./moodcount.component.css']
})
export class MoodcountComponent {
  rad = 0;
  good = 0;
  meh = 0;
  bad = 0;
  awful = 0;

  get totalCount() {
    return this.rad + this.good + this.meh + this.bad + this.awful;
  }

  increment(mood: string) {
    if ((this as any)[mood] !== undefined) {
  (this as any)[mood]++;
}

  }
}
