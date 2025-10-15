import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Adminlogin } from '../models/adminlogin';
import { AdminloginService } from '../services/adminlogin.service';

@Component({
  selector: 'app-adminlogin',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './adminlogin.component.html',
  styleUrls: ['./adminlogin.component.css']
})
export class AdminloginComponent {

  adm: Adminlogin = new Adminlogin()
  constructor(private ads: AdminloginService, private router: Router) { }

  submitdata() {
    this.ads.login(this.adm.emailid, this.adm.password).subscribe(data => {
      if (data.length > 0) {
        alert("adminlogin successful")
        localStorage.setItem("aemailid", this.adm.emailid)
        this.router.navigate(["/"])
      }
    })
  }
}