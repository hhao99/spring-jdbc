import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { UserApp } from './features/user'
@Component({
  selector: 'app-root',
  imports: [RouterOutlet, UserApp],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {}
