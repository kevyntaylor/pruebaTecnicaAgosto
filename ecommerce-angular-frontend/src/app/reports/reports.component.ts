import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReportsService, Reports } from './reports.service';

@Component({
  standalone: true,
  selector: 'app-reports',
  imports: [CommonModule],
  templateUrl: './reports.component.html',
  styleUrls: ['./reports.component.css']
})
export class ReportsComponent implements OnInit {
  data?: Reports;
  constructor(private api: ReportsService) {}
  ngOnInit() { this.api.get().subscribe(r => this.data = r); }
}
