import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReportsService } from '../reports/reports.service';

@Component({
  standalone: true,
  selector: 'app-dashboard',
  imports: [CommonModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  activeCount = 0;
  topProducts: string[] = [];
  topCustomers: string[] = [];
  constructor(private reports: ReportsService) {}
  ngOnInit() {
    this.reports.get().subscribe(r => {
      this.activeCount = r.activeProducts?.length ?? 0;
      this.topProducts = r.topProducts ?? [];
      this.topCustomers = r.topCustomers ?? [];
    });
  }
}
