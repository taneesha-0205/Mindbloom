import { Component } from '@angular/core';
import { trigger, style, animate, transition } from '@angular/animations';
import { Register } from '../models/register';
import { FormsModule } from '@angular/forms';
import { RegisterService } from '../services/register.service'; 
import { Router } from '@angular/router';

@Component({
  selector: 'app-userlogin',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './userlogin.component.html',
  styleUrls: ['./userlogin.component.css'], 
  animations: [
    trigger('fadeIn', [
      transition(':enter', [
        style({ opacity: 0, transform: 'translateY(-20px)' }),
        animate('600ms ease-out', style({ opacity: 1, transform: 'translateY(0)' })),
      ]),
    ]),
  ],
})
export class UserloginComponent{
  reg: Register = new Register();

  constructor(private rs: RegisterService,private router:Router) { }

  submitdata() {
    this.rs.login(this.reg.email,this.reg.password).subscribe(data=>{
      console.log(data)
      if(data.length>0){
        alert("Login Successful")
        localStorage.setItem("semailid",this.reg.email)
        localStorage.setItem("spassword",this.reg.password)
        this.router.navigate(["index"])
      }
      else
        alert("Invalid email or password")
    })
  }
  
}