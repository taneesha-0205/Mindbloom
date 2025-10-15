import { AfterViewInit, Component, ElementRef, ViewChild } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-stats',
  templateUrl: './stats.component.html',
  styleUrls: ['./stats.component.css']
})
export class StatsComponent implements AfterViewInit {
  @ViewChild('moodCanvas', { static: false }) canvasRef!: ElementRef<HTMLCanvasElement>;

  days = ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'];
  scores = [4, 3, 5, 2, 4, 3, 5];
  moods = ['Great 😄', 'Okay 🙂', 'Excellent 🤩', 'Low 😐', 'Great 😄', 'Okay 🙂', 'Excellent 🤩'];

  selectedDay: string = '';
  selectedMood: string = '';
  selectedScore: number | null = null;

  ngAfterViewInit(): void {
    this.drawChart();
  }

  drawChart() {
    const canvas = this.canvasRef.nativeElement;
    const ctx = canvas.getContext('2d');
    if (!ctx) return;

    const width = canvas.width;
    const height = canvas.height;
    const margin = 50;
    const maxScore = 5;
    const minScore = 1;
    const points = this.scores.map((score, i) => {
      const x = margin + (i * (width - 2 * margin)) / (this.scores.length - 1);
      const y = height - margin - ((score - minScore) * (height - 2 * margin)) / (maxScore - minScore);
      return { x, y };
    });

    // Background
    ctx.fillStyle = '#faf5ff';
    ctx.fillRect(0, 0, width, height);

    // Axes
    ctx.strokeStyle = '#ddd';
    ctx.lineWidth = 1;
    ctx.beginPath();
    ctx.moveTo(margin, margin);
    ctx.lineTo(margin, height - margin);
    ctx.lineTo(width - margin, height - margin);
    ctx.stroke();

    // Mood score labels (Y-axis)
    ctx.fillStyle = '#555';
    ctx.font = '14px Arial';
    for (let i = minScore; i <= maxScore; i++) {
      const y = height - margin - ((i - minScore) * (height - 2 * margin)) / (maxScore - minScore);
      ctx.fillText(i.toString(), margin - 25, y + 5);
    }

    // X-axis labels (days)
    this.days.forEach((day, i) => {
      const x = points[i].x;
      ctx.fillText(day, x - 10, height - margin + 25);
    });

    // Draw line
    ctx.strokeStyle = '#9C6ADE';
    ctx.lineWidth = 2;
    ctx.beginPath();
    ctx.moveTo(points[0].x, points[0].y);
    for (let i = 1; i < points.length; i++) ctx.lineTo(points[i].x, points[i].y);
    ctx.stroke();

    // Fill area under curve
    const gradient = ctx.createLinearGradient(0, 0, 0, height);
    gradient.addColorStop(0, 'rgba(156, 106, 222, 0.3)');
    gradient.addColorStop(1, 'rgba(156, 106, 222, 0)');
    ctx.lineTo(points[points.length - 1].x, height - margin);
    ctx.lineTo(points[0].x, height - margin);
    ctx.closePath();
    ctx.fillStyle = gradient;
    ctx.fill();

    // Draw points
    points.forEach((p, i) => {
      ctx.beginPath();
      ctx.arc(p.x, p.y, 6, 0, Math.PI * 2);
      ctx.fillStyle = ['#FF6B6B', '#FFD93D', '#6BCB77', '#4D96FF', '#FFB74D', '#6BCB77', '#FF6B6B'][i];
      ctx.fill();
    });

    // Add click event
    canvas.onclick = (event) => {
      const rect = canvas.getBoundingClientRect();
      const clickX = event.clientX - rect.left;
      const clickY = event.clientY - rect.top;

      points.forEach((p, i) => {
        const dx = p.x - clickX;
        const dy = p.y - clickY;
        if (Math.sqrt(dx * dx + dy * dy) < 10) {
          this.selectedDay = this.days[i];
          this.selectedMood = this.moods[i];
          this.selectedScore = this.scores[i];
        }
      });
    };
  }
}