import { Service, signal} from '@angular/core'
import { httpResource } from '@angular/common/http'

import type { User } from './user'


@Service()
export class UserService {
    private base_url = "http://localhost:8080/api/v1"
    users = httpResource<User[]>( ()=> `${this.base_url}/users`)

}