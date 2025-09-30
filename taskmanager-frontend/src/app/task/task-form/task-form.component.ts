import { Component, Inject } from '@angular/core';
import { MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { TaskService } from '../task.service';
import { TaskListComponent } from '../task-list/task-list.component';

@Component({
  selector: 'app-task-form',
  templateUrl: './task-form.component.html'
})
export class TaskFormComponent {
  task: any = { title: '', description: '', status: 'PENDING' };

  constructor(
    public dialogRef: MatDialogRef<TaskListComponent>,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private taskService: TaskService
  ) {
    if (data.id) {
      this.taskService.getTasks().subscribe(tasks => {
        this.task = tasks.find((t: any) => t.id == data.id) || this.task;
      });
    }
  }

  onSubmit() {
    if (this.task.id) {
      this.taskService.updateTask(this.task.id, this.task).subscribe({
        next: () => this.dialogRef.close(),
        error: (err) => console.error('Update failed:', err)
      });
    } else {
      this.taskService.createTask(this.task).subscribe({
        next: () => this.dialogRef.close(),
        error: (err) => console.error('Creation failed:', err)
      });
    }
  }

  onCancel() {
    this.dialogRef.close();
  }
}