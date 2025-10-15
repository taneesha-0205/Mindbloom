import { Component } from '@angular/core';

@Component({
  selector: 'app-summary',
  templateUrl: './summary.component.html',
  styleUrls: ['./summary.component.scss']
})
export class SummaryComponent {
  date: string = 'Not set';
  mood: string = 'Not selected';
  activities: string[] = []; // Fill with real data as needed
}
