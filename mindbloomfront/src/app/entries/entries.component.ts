import { Component } from '@angular/core';
import { NgIf, NgFor, TitleCasePipe } from '@angular/common';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-entries',
  standalone: true,
  templateUrl: './entries.component.html',
  styleUrls: ['./entries.component.css'],
  imports: [NgIf, NgFor, TitleCasePipe,RouterLink]
})
export class EntriesComponent {
  moods = [
    { emoji: '😊', label: 'Happy', value: 'happy' },
    { emoji: '😢', label: 'Sad', value: 'sad' },
    { emoji: '😡', label: 'Angry', value: 'angry' },
    { emoji: '😴', label: 'Tired', value: 'tired' },
    { emoji: '😎', label: 'Cool', value: 'cool' }
  ];

  selectedMood: string | null = null;
  selectedDate: string = this.formatDate(new Date());
  moodLog: { [date: string]: string } = {};

  calendarDays: (Date | null)[] = [];
  currentMonth: number = new Date().getMonth();
  currentYear: number = new Date().getFullYear();

  saveMessage: string = '';

  constructor(private router:Router) {
    this.generateCalendar(this.currentYear, this.currentMonth);
  }

  selectMood(value: string) {
    this.selectedMood = value;
    this.saveMessage = '';
  }

  saveMood() {
    if (!this.selectedMood) {
      this.saveMessage = 'Please select a mood first.';
      return;
    }

    this.moodLog[this.selectedDate] = this.selectedMood;
    this.saveMessage = `Mood saved for ${this.selectedDate}.`; // Fixed string interpolation
  }

  nextStep() {
    if (!this.selectedMood) {
      this.saveMessage = 'Please select and save a mood before continuing.';
      return;
    }

    this.saveMessage = `Moving forward from ${this.selectedDate}...`; // Fixed string interpolation
    // Here you can navigate to another page or component, e.g., using Angular Router
    // this.router.navigate(['/next-page']); // Uncomment this when you want to navigate to another page
    // For now, just log it
    console.log('Next step clicked');
     this.router.navigate(["/activities"])
  }

  selectDate(date: Date | null) {
    if (!date) return;
    this.selectedDate = this.formatDate(date);
    this.selectedMood = this.moodLog[this.selectedDate] || null;
    this.saveMessage = '';
  }

  formatDate(date: Date): string {
    return date.toISOString().split('T')[0];
  }

  getMoodForDate(date: Date): string | null {
    return this.moodLog[this.formatDate(date)] || null;
  }

  getEmojiForDate(date: Date): string | null {
    const moodValue = this.getMoodForDate(date);
    const mood = this.moods.find(m => m.value === moodValue);
    return mood ? mood.emoji : null;
  }

  generateCalendar(year: number, month: number) {
    const firstDay = new Date(year, month, 1);
    const lastDay = new Date(year, month + 1, 0);

    const daysInMonth = lastDay.getDate();
    const startDay = firstDay.getDay();

    this.calendarDays = [];

    for (let i = 0; i < startDay; i++) {
      this.calendarDays.push(null); // Empty cells before the start of the month
    }

    for (let day = 1; day <= daysInMonth; day++) {
      this.calendarDays.push(new Date(year, month, day));
    }
  }

  previousMonth() {
    if (this.currentMonth === 0) {
      this.currentMonth = 11;
      this.currentYear -= 1;
    } else {
      this.currentMonth -= 1;
    }
    this.generateCalendar(this.currentYear, this.currentMonth);
  }

  nextMonth() {
    if (this.currentMonth === 11) {
      this.currentMonth = 0;
      this.currentYear += 1;
    } else {
      this.currentMonth += 1;
    }
    this.generateCalendar(this.currentYear, this.currentMonth);
  }

  get monthName(): string {
    return new Date(this.currentYear, this.currentMonth).toLocaleString('default', { month: 'long' });
  }
}
