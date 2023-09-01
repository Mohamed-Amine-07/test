import { Component, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { LANGUAGES } from 'app/config/language.constants';
import { IUser } from '../user-management.model';
import { UserManagementService } from '../service/user-management.service';

const userTemplate = {} as IUser;

const newUser: IUser = {
  enabled: true,
  password: 'Generix@123!',
} as IUser;

@Component({
  selector: 'jhi-user-mgmt-update',
  templateUrl: './user-management-update.component.html',
})
export class UserManagementUpdateComponent implements OnInit {
  languages = LANGUAGES;
  authorities: any[] = [];
  isSaving = false;

  editForm = new FormGroup({
    id: new FormControl(userTemplate.id),
    username: new FormControl(userTemplate.username, {
      nonNullable: true,
      validators: [
        Validators.required,
        Validators.minLength(1),
        Validators.maxLength(50),
        Validators.pattern('^[a-zA-Z0-9!$&*+=?^_`{|}~.-]+@[a-zA-Z0-9-]+(?:\\.[a-zA-Z0-9-]+)*$|^[_.@A-Za-z0-9-]+$'),
      ],
    }),
    firstName: new FormControl(userTemplate.firstName, { validators: [Validators.maxLength(50)] }),
    lastName: new FormControl(userTemplate.lastName, { validators: [Validators.maxLength(50)] }),
    email: new FormControl(userTemplate.email, {
      nonNullable: true,
      validators: [Validators.minLength(5), Validators.maxLength(254), Validators.email],
    }),
    enabled: new FormControl(userTemplate.enabled, { nonNullable: true }),
    roles: new FormControl(userTemplate.roles, { nonNullable: true }),
    password: new FormControl(userTemplate.password),
  });

  public errSubmit: String = '';
  public togglePassword: boolean = true;
  public password: 'password' | 'text' = 'password';

  constructor(private userService: UserManagementService, private route: ActivatedRoute) {}

  ngOnInit(): void {
    this.errSubmit = '';
    this.route.data.subscribe(({ user }) => {
      if (user) {
        this.editForm.setControl('lastName', new FormControl(userTemplate.password));
        this.editForm.reset(user);
      } else {
        this.editForm.addControl(
          'password',
          new FormControl(userTemplate.password, { validators: [Validators.required, Validators.minLength(5), Validators.maxLength(50)] })
        );
        this.editForm.reset(newUser);
      }
    });
    this.userService.authorities().subscribe(authorities => {
      if (authorities) {
        authorities.forEach(el => {
          const auth = {
            id: el.id,
            name: el.name,
          };
          this.authorities.push(auth);
        });
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.errSubmit = '';
    this.isSaving = true;
    const user = this.editForm.getRawValue();
    if (user.id !== null) {
      this.userService.update(user).subscribe({
        next: () => this.onSaveSuccess(),
        error: er => {
          console.log(er);
          this.onSaveError(er);
        },
      });
    } else {
      this.userService.create(user).subscribe({
        next: () => this.onSaveSuccess(),
        error: er => {
          console.log(er);
          this.onSaveError(er);
        },
      });
    }
  }

  private onSaveSuccess(): void {
    this.isSaving = false;
    this.previousState();
  }

  private onSaveError(err?: any): void {
    this.errSubmit = '';
    if (err && err.error && err.error.detail) {
      const indexMsg = err.error.detail.indexOf('"errorMessage":');
      if (indexMsg != -1) {
        this.errSubmit = err.error.detail.substring(indexMsg + 16, err.error.detail.length - 3);
      } else {
        this.errSubmit = err.error.detail;
      }
    } else {
      this.errSubmit = 'Une erreur a été rencontrée. Veuillez contacter votre administrateur système.';
    }
    this.isSaving = false;
  }

  isSelected(value: any, authority: any): boolean {
    return value && (value as Array<any>).some(el => el && el.name == authority.name);
  }
  public showPassword(): void {
    this.togglePassword = !this.togglePassword;
    if (this.togglePassword) {
      this.password = 'password';
    } else {
      this.password = 'text';
    }
  }
}
