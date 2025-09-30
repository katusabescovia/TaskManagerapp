import { Component, Inject, OnInit } from '@angular/core';
import { MatDialogRef, MAT_DIALOG_DATA, MatDialogModule } from '@angular/material/dialog';
import { TaskService } from '../task.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-task-form',
  standalone: true,
  imports: [FormsModule, CommonModule, MatDialogModule],
  templateUrl: './task-form.component.html',
  styleUrls: ['./task-form.component.scss']
})
export class TaskFormComponent implements OnInit {
  task: any = { title: '', description: '', status: 'PENDING' };

  constructor(
    public dialogRef: MatDialogRef<TaskFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private taskService: TaskService
  ) {}

  ngOnInit() {
    if (this.data && this.data.id) {
      this.taskService.getTasks().subscribe(tasks => {
        const foundTask = tasks.find((t: any) => t.id == this.data.id);
        if (foundTask) {
          this.task = { ...foundTask };
        }
      });
    }
  }

  onSubmit() {
    if (this.task.id) {
      console.log('Updating task:', this.task);
      this.taskService.updateTask(this.task.id, this.task).subscribe({
        next: () => this.dialogRef.close(true),
        error: (err) => console.error('Update failed:', err)
      });
    } else {
      console.log('Creating task:', this.task);
      this.taskService.createTask(this.task).subscribe({
        next: () => this.dialogRef.close(true),
        error: (err) => console.error('Creation failed:', err)
      });
    }
  }

  onCancel() {
    this.dialogRef.close();
  }
}