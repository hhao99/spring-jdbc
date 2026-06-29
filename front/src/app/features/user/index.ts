import { Component } from '@angular/core';
import { UserList } from './list'
import { UserNew } from './new'

import type { User } from './user.d'
@Component({
  selector: 'user-app',
  imports: [UserList, UserNew],
  template: `
    <div>
      <h1>User List</h1>
      <user-new />
      <user-list />
    </div>
  `
})
export class UserApp {
  
}
