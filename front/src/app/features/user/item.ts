import { Component, input } from '@angular/core';
import type { User } from './user'
@Component({
  selector: "user-item",
  imports: [],
  template: `
    <li>
      <span class="m-4">{{user()?.id}}</span>
      <span class="m-4">{{user()?.name}}</span>
    </li>
  `
})
export class UserItem {
  user = input<User>()
}
