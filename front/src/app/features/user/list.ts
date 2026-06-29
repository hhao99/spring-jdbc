import { Component, input, inject } from '@angular/core';
import type { User } from './user.d'
import { UserItem } from './item'

import { UserService } from './user.service'
@Component({
  selector: 'user-list',
  imports: [ UserItem ],
  providers:[UserService],
  template: `
    <div>
      @if(users.hasValue()) {
        @for (user of users.value(); track user.id) {
          <user-item [user]="user" />
        }
      }
      @else {
        <h1>No Users or is is loading...</h1>
      }
      
      
      
    </div>
  `
})
export class UserList {
  private userService = inject(UserService)
  users = this.userService.users
}
