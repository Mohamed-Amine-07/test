export interface IUser {
  id?: string | null;
  username?: string | null;
  firstName?: string | null;
  lastName?: string | null;
  email?: string;
  enabled?: boolean;
  roles?: any;
  password?: string | null;
}

export class User implements IUser {
  constructor(
    public id?: string | null,
    public username?: string | null,
    public firstName?: string | null,
    public lastName?: string | null,
    public email?: string,
    public enabled?: boolean,
    public roles?: any,
    public password?: string | null
  ) {}
}
