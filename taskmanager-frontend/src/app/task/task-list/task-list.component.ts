import { Component, OnInit } from '@angular/core';
import { TaskService } from '../task.service';
import { MatDialog } from '@angular/material/dialog';
import { TaskFormComponent } from '../task-form/task-form.component';

@Component({
  selector: 'app-task-list',
  templateUrl: './task-list.component.html'
})
export class TaskListComponent implements OnInit {
  tasks: any[] = [];
  loading = false;
  error: string | null = null;
  success: string | null = null;

  constructor(private taskService: TaskService, public dialog: MatDialog) {}

  ngOnInit() {
    this.loadTasks();
  }

  loadTasks() {
    this.loading = true;
    this.error = null;
    this.success = null;
    this.taskService.getTasks().subscribe({
      next: (data) => { this.tasks = data; this.loading = false; },
      error: (err) => { this.error = 'Failed to load tasks: ' + err.message; this.loading = false; }
    });
  }

  editTask(id: number) {
    this.dialog.open(TaskFormComponent, { data: { id } });
  }

  deleteTask(id: number) {
    if (confirm('Are you sure?')) {
      this.taskService.deleteTask(id).subscribe({
        next: () => { this.success = 'Task deleted'; this.loadTasks(); },
        error: (err) => { this.error = 'Deletion failed: ' + err.message; }
      });
    }
  }

  openAddTask() {
    this.dialog.open(TaskFormComponent);
  }
}